package eu.pb4.predicate.impl;

import net.fabricmc.fabric.api.permission.v1.PermissionContextOwner;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.PermissionLevel;

public class FabricPermissionBridge {

    public static boolean checkPermission(PermissionContextOwner player, Identifier permission, PermissionLevel level) {
        return player.checkPermission(permission, level);
    }

    public static boolean checkPermission(PermissionContextOwner player, Identifier permission, boolean defaultValue) {
        return player.checkPermission(permission, defaultValue);
    }
}