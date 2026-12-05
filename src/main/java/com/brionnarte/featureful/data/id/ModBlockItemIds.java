package com.brionnarte.featureful.data.id;

import com.brionnarte.featureful.Featureful;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class ModBlockItemIds {
    public static final BlockItemId SUSPICIOUS_SNIFFER_EGG = create("suspicious_sniffer_egg");
    
    private static BlockItemId create(String name) {
        Identifier id = Featureful.id(name);
        return BlockItemId.create(id, id);
    }
}
