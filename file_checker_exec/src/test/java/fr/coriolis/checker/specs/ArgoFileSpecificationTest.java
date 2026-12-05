package fr.coriolis.checker.specs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import fr.coriolis.checker.core.ArgoDataFile;
import fr.coriolis.checker.tables.ArgoNVSReferenceTable;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

public class ArgoFileSpecificationTest {

  @Test
  public void testClearExtraDimensions() throws Exception {
    Path specDir = null;
    boolean useInternalSpecs = true;
    ArgoNVSReferenceTable argoNVSReferenceTable = ArgoNVSReferenceTable.initialize(useInternalSpecs, specDir);
    boolean fullSpec = false;
    Path inFile = Paths.get("src/test/netcdf-test-files/TEST_PROFILE_0007/BR5905501_239.nc");

    try (ArgoDataFile argoDataFile = ArgoDataFile.open(argoNVSReferenceTable, inFile, useInternalSpecs, specDir, fullSpec, "coriolis")){
      ArgoFileSpecification argoFileSpecification = argoDataFile.getFileSpec();
      argoFileSpecification.addExtraDimension("N_VALUES20", 20);
      argoFileSpecification.addExtraDimension("N_VALUES30", 30);
      List<String> argoDimensions = argoFileSpecification.getDimensions().stream().map(ArgoDimension::getName).collect(Collectors.toList());
      assertEquals(Arrays.asList(
          "DATE_TIME",
          "STRING1024",
          "STRING256",
          "STRING64",
          "STRING32",
          "STRING16",
          "STRING8",
          "STRING4",
          "STRING2",
          "N_PROF",
          "N_PARAM",
          "N_LEVELS",
          "N_CALIB",
          "N_HISTORY",
          "STRING64|STRING32",
          "N_VALUES20",
          "N_VALUES30"
      ), argoDimensions);

      argoFileSpecification.clearExtraDimensions();

      argoDimensions = argoFileSpecification.getDimensions().stream().map(ArgoDimension::getName).collect(Collectors.toList());
      assertEquals(Arrays.asList(
          "DATE_TIME",
          "STRING1024",
          "STRING256",
          "STRING64",
          "STRING32",
          "STRING16",
          "STRING8",
          "STRING4",
          "STRING2",
          "N_PROF",
          "N_PARAM",
          "N_LEVELS",
          "N_CALIB",
          "N_HISTORY",
          "STRING64|STRING32"
      ), argoDimensions);
    }

  }

}