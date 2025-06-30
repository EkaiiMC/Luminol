package me.earthme.luminol.config.modules.optimizations;

import me.earthme.luminol.config.flags.ConfigInfo;
import me.earthme.luminol.config.EnumConfigCategory;
import me.earthme.luminol.config.IConfigModule;

public class HopperOptimizationConfig implements IConfigModule {
    @ConfigInfo(baseName = "enabled", comments = """
        Option to enable Paper hopper optmizations""")
    public static boolean enabled = true;

    @Override
    public EnumConfigCategory getCategory() {
        return EnumConfigCategory.OPTIMIZATIONS;
    }

    @Override
    public String getBaseName() {
        return "optimize_hoppers";
    }
}
