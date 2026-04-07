package org.skriptlang.skript.bukkit.entity;

import ch.njol.skript.classes.Changer;
import ch.njol.skript.doc.Description;
import ch.njol.skript.doc.Examples;
import ch.njol.skript.doc.Name;
import ch.njol.skript.doc.Since;
import ch.njol.skript.expressions.base.SimplePropertyExpression;
import ch.njol.util.coll.CollectionUtils;
import org.bukkit.Location;
import org.bukkit.entity.EyeOfEnder;
import org.bukkit.inventory.ItemStack;
import org.eclipse.jdt.annotation.Nullable;

@Name("Eye of Ender Properties")
@Description({
    "Target location: The location the eye of ender is flying towards.",
    "Item: The item the eye of ender will drop or carry.",
    "Shatter: Whether the eye of ender will shatter into an item when it stops.",
    "Despawn timer: The amount of ticks until the eye of ender despawns or stops."
})
@Examples({
    "set target location of spawned eye of ender to player's location",
    "set item of eye of ender to diamond",
    "set shatter of eye of ender to false",
    "set despawn timer of eye of ender to 100"
})
@Since("2.14.0")
public class EyeOfEnderProperties extends SimplePropertyExpression<EyeOfEnder, Object> {

    static {
        SimplePropertyExpression.register(EyeOfEnderProperties.class, Location.class, "target[ ]location", "eye[s] [of] ender");
        SimplePropertyExpression.register(EyeOfEnderProperties.class, ItemStack.class, "[carried] item", "eye[s] [of] ender");
        SimplePropertyExpression.register(EyeOfEnderProperties.class, Boolean.class, "shatter[ed]", "eye[s] [of] ender");
        SimplePropertyExpression.register(EyeOfEnderProperties.class, Number.class, "despawn[ ]timer", "eye[s] [of] ender");
    }

    @Override
    @Nullable
    public Object convert(EyeOfEnder entity) {
        String prop = getProperty();
        if (prop.contains("location")) {
            return entity.getTarget();
        } else if (prop.contains("item")) {
            return entity.getItem();
        } else if (prop.contains("shatter")) {
            return entity.shouldDrop();
        } else if (prop.contains("timer")) {
            return entity.getDuration();
        }
        return null;
    }

    @Override
    public void change(EyeOfEnder entity, @Nullable Object delta, Changer.ChangeMode mode) {
        String prop = getProperty();
        if (prop.contains("location")) {
            if (delta instanceof Location loc) {
                entity.setTarget(loc);
            }
        } else if (prop.contains("item")) {
            if (delta instanceof ItemStack item) {
                entity.setItem(item);
            }
        } else if (prop.contains("shatter")) {
            if (delta instanceof Boolean bool) {
                entity.setShouldDrop(bool);
            }
        } else if (prop.contains("timer")) {
            if (delta instanceof Number num) {
                entity.setDuration(num.intValue());
            }
        }
    }

    @Override
    public @Nullable Class<?>[] acceptChange(Changer.ChangeMode mode) {
        if (mode == Changer.ChangeMode.SET || mode == Changer.ChangeMode.DELETE) {
            return CollectionUtils.array(getReturnType());
        }
        return null;
    }

    @Override
    public Class<? extends Object> getReturnType() {
        String prop = getProperty();
        if (prop.contains("location")) {
            return Location.class;
        } else if (prop.contains("item")) {
            return ItemStack.class;
        } else if (prop.contains("shatter")) {
            return Boolean.class;
        } else if (prop.contains("timer")) {
            return Number.class;
        }
        return Object.class;
    }

    @Override
    protected String getPropertyName() {
        return getProperty();
    }
}
