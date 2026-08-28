package com.ozthe1st.sas.util;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.settings.KeyConflictContext;
import org.lwjgl.glfw.GLFW;

public class KeyBinding {

    public static final String KEY_CATEGORY_MAGIC = "key.category.attunment";
    public static final String KEY_ACTIVATE = "key.sas.activate";
    public static final String KEY_WHEEL = "key.sas.activate_wheel";

    public static final KeyMapping ACTIVATE_KEY = new KeyMapping(KEY_ACTIVATE, KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_X, KEY_CATEGORY_MAGIC);
    public static final KeyMapping WHEEL_KEY = new KeyMapping(KEY_WHEEL, KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_H, KEY_CATEGORY_MAGIC);



}
