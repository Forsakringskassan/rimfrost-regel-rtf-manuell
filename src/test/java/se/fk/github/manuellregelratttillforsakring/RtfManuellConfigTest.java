package se.fk.github.manuellregelratttillforsakring;

import org.junit.jupiter.api.Test;
import se.fk.rimfrost.framework.regel.integration.config.YamlConfigLoader;
import se.fk.rimfrost.framework.regel.logic.config.RegelConfig;

import java.io.FileNotFoundException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Kontrollerar den driftsatta config.yaml (testerna i övrigt använder config-test.yaml).
 */
class RtfManuellConfigTest
{
   private static final Path CONFIG_PATH = Path.of("src/main/resources/config.yaml");

   @Test
   void uppgiftensNamnArNeutraltForAllaFormaner() throws FileNotFoundException
   {
      RegelConfig config = YamlConfigLoader.loadFromFile(CONFIG_PATH, RegelConfig.class);

      assertEquals("Bedöm rätt till ersättning", config.getSpecifikation().getNamn());
   }
}
