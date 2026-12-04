/*
 * Copyright (C) 2024 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.wm.shell;

/**
 * Gradle build placeholder for {@code com_android_wm_shell_flags_lib} (aconfig-generated
 * {@code com.android.wm.shell.Flags} from frameworks/base/libs/WindowManager/Shell).
 *
 * <p>Only the flags referenced by Launcher3 are included. Defaults mirror the Android 15
 * release config.
 */
public final class Flags {

    private Flags() {}

    /** Shell flag: app pairs on the home screen / taskbar. */
    public static boolean enableAppPairs() { return true; }

    /** Shell flag: contextual split screen from launcher. */
    public static boolean enableSplitContextual() { return true; }

    /** Shell flag: split in portrait with left/right layout. */
    public static boolean enableLeftRightSplitInPortrait() { return true; }

    /** Shell flag: tiny (compacted) taskbar. */
    public static boolean enableTinyTaskbar() { return true; }

    /** Shell flag: unify taskbar and navbar. */
    public static boolean enableTaskbarNavbarUnification() { return true; }

    /** Shell flag: bubbles retrievable from overview. */
    public static boolean enableRetrievableBubbles() { return true; }
}
