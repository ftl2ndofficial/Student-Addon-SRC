import java.util.List;

public final class SpawnerESP2 {
   private static volatile List<SpawnerESP1> Eb = List.of();

   private SpawnerESP2() {
   }

   public static List<SpawnerESP1> se() {
      return Eb;
   }

   public static void sf(List<SpawnerESP1> next) {
      Eb = a.isEmpty() ? List.of() : List.copyOf(a);
   }
}
