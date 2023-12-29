package fr.lagirafe.database;

import fr.lagirafe.devicetypes.model.DeviceType;
import fr.lagirafe.devicetypes.repository.DeviceTypeRepository;
import fr.lagirafe.reparations.model.Reparation;
import fr.lagirafe.reparations.model.ReparationStatus;
import fr.lagirafe.reparations.repository.ReparationRepository;
import fr.lagirafe.workbenches.model.Workbench;
import fr.lagirafe.workbenches.model.WorkbenchStatus;
import fr.lagirafe.workbenches.repository.WorkbenchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static fr.lagirafe.reparations.model.ReparationStatus.*;
import static fr.lagirafe.workbenches.model.WorkbenchStatus.CLOSED;
import static fr.lagirafe.workbenches.model.WorkbenchStatus.CLOSING;
import static fr.lagirafe.workbenches.model.WorkbenchStatus.OPEN;

@Component
public class InMemoryDatabaseInitializer {

    @Autowired
    private DeviceTypeRepository deviceTypeRepository;
    @Autowired
    private ReparationRepository reparationRepository;
    @Autowired
    private WorkbenchRepository workbenchRepository;


    @PostConstruct
    protected void initDatabase() {
        skipSequenceNumbers((RepositoryWithSequenceNumberMock) reparationRepository, 375);
        skipSequenceNumbers((RepositoryWithSequenceNumberMock) workbenchRepository, 23);

        DeviceType dt0 = generateDeviceType("0000", "Non défini");
        DeviceType dt1 = generateDeviceType("1001", "Ordinateur portable");
        DeviceType dt2 = generateDeviceType("1002", "Ordinateur fixe");
        DeviceType dt3 = generateDeviceType("2001", "Cafetière");
        DeviceType dt4 = generateDeviceType("2002", "Grille-pain");
        DeviceType dt5 = generateDeviceType("2003", "Gaufrier");
        DeviceType dt6 = generateDeviceType("3001", "Chaîne hifi");
        Stream.of(dt0, dt1, dt2, dt3, dt4, dt5, dt6).forEachOrdered(deviceTypeRepository::createDeviceType);

        Workbench w1 = generateWorkbench(1, OPEN, "Philippe", "2001", "2002", "2003");
        Workbench w2 = generateWorkbench(2, OPEN, "Karim", "1001", "1002", "3001");
        Workbench w3 = generateWorkbench(3, CLOSING, "Fred", "1001", "1002");
        Workbench w4 = generateWorkbench(4, OPEN, "Émeline", "1002", "2001", "2002", "2003");
        Workbench w5 = generateWorkbench(5, OPEN, "Amandine", "1001", "1002", "2001", "2002", "2003", "3001");
        generateClosedWorkbenches(12, new ArrayList<>(List.of(w1, w2, w3, w4, w5))).forEach(workbenchRepository::createWorkbench);
        Stream.of(w1, w2, w3, w4, w5).forEachOrdered(workbenchRepository::createWorkbench);

        Reparation r11 = generateReparation(w1, dt4, null, SUCCEEDED, 75, 12);
        Reparation r12 = generateReparation(w1, dt3, null, SUCCEEDED, 60, 35);
        Reparation r13 = generateReparation(w1, dt0, "Console de jeux", IN_PROGRESS, 21, null);
        Reparation r14 = generateReparation(w1, dt4, null, WAITING, null, null);

        Reparation r21 = generateReparation(w2, dt1, null, SUCCEEDED, 75, 12);
        Reparation r22 = generateReparation(w2, dt1, null, CANCELED, 60, null);
        Reparation r23 = generateReparation(w2, dt6, null, SUCCEEDED, 25, 4);
        Reparation r24 = generateReparation(w2, dt6, null, IN_PROGRESS, 21, null);
        Reparation r25 = generateReparation(w2, dt2, null, WAITING, null, null);

        Reparation r31 = generateReparation(w3, dt1, null, SUCCEEDED, 75, 12);
        Reparation r32 = generateReparation(w3, dt2, null, SUCCEEDED, 60, 35);
        Reparation r33 = generateReparation(w3, dt2, null, IN_PROGRESS, 21, null);
        Reparation r34 = generateReparation(w3, dt0, "Imprimante", WAITING, null, null);

        Reparation r41 = generateReparation(w4, dt4, null, SUCCEEDED, 75, 12);
        Reparation r42 = generateReparation(w4, dt3, null, SUCCEEDED, 60, 35);
        Reparation r43 = generateReparation(w4, dt1, null, SUCCEEDED, 21, 6);
        Reparation r44 = generateReparation(w4, dt4, null, SUCCEEDED, 10, 10);

        Reparation r51 = generateReparation(w5, dt3, null, SUCCEEDED, 75, 12);
        Reparation r52 = generateReparation(w5, dt1, null, SUCCEEDED, 60, 35);
        Reparation r53 = generateReparation(w5, dt4, null, IN_PROGRESS, 21, null);
        Reparation r54 = generateReparation(w5, dt5, null, WAITING, null, null);
        Reparation r55 = generateReparation(w5, dt2, null, WAITING, null, null);
        Reparation r56 = generateReparation(w5, dt3, null, WAITING, null, null);
        Stream.of(
                r11, r12, r13, r14,
                r21, r22, r23, r24, r25,
                r31, r32, r33, r34,
                r41, r42, r43, r44,
                r51, r52, r53, r54, r55, r56
        ).forEachOrdered(reparationRepository::createReparation);
    }

    private Reparation generateReparation(Workbench workbench, DeviceType deviceType, String deviceTypeLabel, ReparationStatus status, Integer startedMinutesAgo, Integer duration) {
        return new Reparation() {{
            setCustomerNumber((int) (LocalDateTime.now().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() % Integer.MAX_VALUE));
            setDeviceType(deviceType);
            setDeviceTypeExtraLabel(deviceTypeLabel);
            setWorkbench(workbench);
            setStatus(status);
            if (status != WAITING) {
                LocalDateTime startDate = LocalDateTime.now().minusMinutes(startedMinutesAgo);
                setStartDate(startDate);

                if (status == SUCCEEDED) {
                    setEndDate(startDate.plusMinutes(duration));
                }
            }
        }};
    }

    private void skipSequenceNumbers(RepositoryWithSequenceNumberMock repository, int offset) {
        for (int i = 0; i < offset; i++) {
            repository.incrementSequenceNumber();
        }
    }

    private DeviceType generateDeviceType(String code, String label) {
        return new DeviceType() {{
            setCode(code);
            setLabel(label);
        }};
    }

    private Workbench generateWorkbench(int workbenchNumber, WorkbenchStatus status, String repairerName, String... deviceTypes) {
        Collection<String> deviceTypesCodesList = new HashSet<>();
        deviceTypesCodesList.add("0000");
        deviceTypesCodesList.addAll(Arrays.asList(deviceTypes));

        return new Workbench() {{
            setWorkbenchNumber(workbenchNumber);
            setStatus(status);
            setRepairerName(repairerName);
            setDeviceTypeCodes(deviceTypesCodesList);
        }};
    }

    private Collection<Workbench> generateClosedWorkbenches(int nbToCreate, List<Workbench> existingWorkbenches) {
        Random random = new Random();
        return IntStream.range(0, nbToCreate)
                .mapToObj(ignored -> {
                    Collections.shuffle(existingWorkbenches, random);

                    return existingWorkbenches.iterator().next();
                })
                .map(reference -> new Workbench() {{
                    setWorkbenchNumber(random.nextInt(existingWorkbenches.size()) + 1);
                    setStatus(CLOSED);
                    setRepairerName(reference.getRepairerName());
                    setDeviceTypeCodes(reference.getDeviceTypeCodes());
                }})
                .collect(Collectors.toList());
    }
}
