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

package com.android.window.flags;

/**
 * Gradle build placeholder for {@code com.android.window.flags.window-aconfig-java}
 * (aconfig-generated {@code com.android.window.flags.Flags} from frameworks/base Window).
 *
 * <p>Only the flags referenced by Launcher3 are included.
 */
public final class Flags {

    private Flags() {}

    /** WM flag: desktop windowing mode available on the device. */
    public static boolean enableDesktopWindowingMode() { return true; }
}
