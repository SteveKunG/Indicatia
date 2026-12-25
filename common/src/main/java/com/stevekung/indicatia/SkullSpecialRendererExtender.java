package com.stevekung.indicatia;

import net.minecraft.resources.Identifier;

public interface SkullSpecialRendererExtender
{
    default void indicatia$setTexture(Identifier texture)
    {
        throw new AssertionError("Implemented via mixin");
    }
}