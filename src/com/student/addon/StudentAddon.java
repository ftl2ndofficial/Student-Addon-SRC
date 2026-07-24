package com.student.addon;

import com.mojang.logging.LogUtils;
import meteordevelopment.meteorclient.addons.GithubRepo;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.slf4j.Logger;

/* JADX INFO: compiled from: StudentAddon.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:StudentAddon.class */
public class StudentAddon extends MeteorAddon {
    public static final Logger tr;
    public static final Category gJ;
    public static final Category ak;
    public static final Category dG;
    public static final HudGroup pv;
    

    

    static {
        tr = LogUtils.getLogger();
        gJ = new Category("Student");
        ak = new Category("Student pvp");
        dG = new Category("Student esp");
        pv = new HudGroup("Student");
    }

    public void onInitialize() {
        tr.info("Student Addon");
        Hud.get().register(StatsHud.Bw);
        Modules.get().add(new EntityNotifier());
        Modules.get().add(new ItemSwap());
        Modules.get().add(new AutoFillItem());
        Modules.get().add(new CommandPlayerList());
        Modules.get().add(new RTPFinderBase());
        Modules.get().add(new BlockAttackEntity());
        Modules.get().add(new ShopBuyer());
        Modules.get().add(new AHSeller());
        Modules.get().add(new AntiTrap());
        Modules.get().add(new CrystalLegit());
        Modules.get().add(new AutoOrder());
        Modules.get().add(new HighPing());
        Modules.get().add(new FakeNotifier());
        Modules.get().add(new SetupHotbar());
        Modules.get().add(new DropHotbar());
        Modules.get().add(new AutoLogin());
        Modules.get().add(new SpawnerProtect());
        Modules.get().add(new KeyPearl());
        Modules.get().add(new AutoSell());
        Modules.get().add(new AnchorMacro());
        Modules.get().add(new StudentFreeCam());
        Modules.get().add(new AutoInvTotem());
        Modules.get().add(new FakeScoreboard());
        Modules.get().add(new AutoWalk());
        Modules.get().add(new AutoMine());
        Modules.get().add(new SafeWalk());
        Modules.get().add(new AutoFirework());
        Modules.get().add(new TNTMinecartMacro());
        Modules.get().add(new ClusterFinder());
        Modules.get().add(new DropItemGui());
        Modules.get().add(new TunnelFinderBase());
        Modules.get().add(new ChunkFinder());
        Modules.get().add(new DripstoneESP());
        Modules.get().add(new CustomCrosshair());
        Modules.get().add(new AutoJoin());
        Modules.get().add(new DropItem());
        Modules.get().add(new FreezePlayer());
        Modules.get().add(new TotemSize());
        Modules.get().add(new SwingHand());
        Modules.get().add(new TrapBuild());
        Modules.get().add(new CrafterSetup());
        Modules.get().add(new MaceElytraMacro());
        Modules.get().add(new WindPearlMacro());
        Modules.get().add(new ChatColorPicker());
        Modules.get().add(new SpawnerDropper());
        Modules.get().add(new MaceKiller());
        Modules.get().add(new AhSniper());
        Modules.get().add(new StudentAura());
        Modules.get().add(new AutoBuff());
        Modules.get().add(new GrownFarmEsp());
        Modules.get().add(new BedrockVoidESP());
        Modules.get().add(new TreeFarm());
        Modules.get().add(new ArrowDamage());
        Modules.get().add(new AimAssist());
        Modules.get().add(new MushroomFarm());
        Modules.get().add(new AutoTotemStudent());
        Modules.get().add(new SpawnerOrder());
        Modules.get().add(new TunnelESP());
        Modules.get().add(new EntityHider());
        Modules.get().add(new StealItems());
        Modules.get().add(new KelpESP());
        Modules.get().add(new AutoSex());
        Modules.get().add(new RegionMap());
        Modules.get().add(new FastMoveItem());
        Modules.get().add(new SortInventory());
        Modules.get().add(new BedrockPocketESP());
    }

    public void onRegisterCategories() {
        Modules.registerCategory(gJ);
        Modules.registerCategory(ak);
        Modules.registerCategory(dG);
    }

    public String getPackage() {
        return "com.student.addon";
    }

    public GithubRepo getRepo() {
        return new GithubRepo("MeteorDevelopment", "meteor-addon-template");
    }
}
