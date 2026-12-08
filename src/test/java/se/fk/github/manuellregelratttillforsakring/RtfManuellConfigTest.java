package se.fk.github.manuellregelratttillforsakring;

import org.junit.jupiter.api.Test;
import se.fk.rimfrost.framework.regel.integration.config.YamlConfigLoader;
import se.fk.rimfrost.framework.regel.logic.config.RegelConfig;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Kontrollerar den driftsatta config.yaml från classpath (testerna i övrigt använder config-test.yaml).
 */
class RtfManuellConfigTest
{
   @Test
   void uppgiftensNamnArNeutraltForAllaFormaner()
   {
      RegelConfig config = YamlConfigLoader.loadFromClasspath("config.yaml", RegelConfig.class);

      assertEquals("Bedöm rätt till ersättning", config.getSpecifikation().getNamn());
   }
}
