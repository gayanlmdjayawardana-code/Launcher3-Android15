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

package com.android.launcher3;

/**
 * Gradle build replacement for the aconfig-generated {@code com.android.launcher3.Flags} class.
 *
 * <p>In the AOSP/Soong build this class is generated from {@code aconfig/*.aconfig} via
 * {@code java_aconfig_library}. For the Gradle build all flags are hard-coded to {@code true}
 * (release defaults). Edit the values below to toggle individual features.
 *
 * <p>Generated from aconfig/launcher.aconfig + aconfig/launcher_search.aconfig.
 */
public final class Flags {

    private Flags() {}

    // ---- launcher.aconfig (namespace: launcher) ----

    /** Expand and collapse pause work button while scrolling. */
    public static boolean enableExpandingPauseWorkButton() { return true; }

    /** Enables two line label inside all apps. */
    public static boolean enableTwolineAllapps() { return true; }

    /** Enables visibility in home settings to see the toggle to turn on/off two lines in all apps. */
    public static boolean enableTwolineToggle() { return true; }

    /** Enable a grid-only overview without a focused task. */
    public static boolean enableGridOnlyOverview() { return true; }

    /** Enables cursor hover states for certain elements. */
    public static boolean enableCursorHoverStates() { return true; }

    /** Enables new workspace grid calculations method. */
    public static boolean enableResponsiveWorkspace() { return true; }

    /** Enable updated overview icon and menu within task. */
    public static boolean enableOverviewIconMenu() { return true; }

    /** Enables focus states outline for launcher. */
    public static boolean enableFocusOutline() { return true; }

    /** Enables taskbar with no recreation from lifecycle changes of TaskbarActivityContext. */
    public static boolean enableTaskbarNoRecreate() { return true; }

    /** Enables launcher to listen to all transitions that include home activity. */
    public static boolean enableHomeTransitionListener() { return true; }

    /** Enables taskbar pinning to allow user to switch between transient and persistent taskbar. */
    public static boolean enableTaskbarPinning() { return true; }

    /** Enables taskbar customization framework. */
    public static boolean enableTaskbarCustomization() { return true; }

    /** Enables two pane widget picker for unfolded foldables. */
    public static boolean enableUnfoldedTwoPanePicker() { return true; }

    /** Enables full width two pane widget picker for tablets in landscape and portrait. */
    public static boolean enableTabletTwoPanePickerV2() { return true; }

    /** Enables two panel settings when on large enough displays. */
    public static boolean enableTwoPaneLauncherSettings() { return true; }

    /** Enable predictive back gesture on Launcher (including all apps and widget picker). */
    public static boolean enablePredictiveBackGesture() { return true; }

    /** Enables don't suggest app shortcut for suggested apps. */
    public static boolean enableShortcutDontSuggestApp() { return true; }

    /** Enables support for archived apps in Launcher3, such as empty progress bar etc. */
    public static boolean enableSupportForArchiving() { return true; }

    /** Enables long-press shortcut to install a copy of an app to Private space. */
    public static boolean enablePrivateSpaceInstallShortcut() { return true; }

    /** Enables logging of Launcher restore metrics to the Backup & Restore team. */
    public static boolean enableLauncherBrMetricsFixed() { return true; }

    /** Enables unlock animation after device reboot. */
    public static boolean enableRebootUnlockAnimation() { return true; }

    /** Enables async inflation of workspace icons. */
    public static boolean enableWorkspaceInflation() { return true; }

    /** Tie unfold animation with state animation. */
    public static boolean enableUnfoldStateAnimation() { return true; }

    /** Enables support for RemoteViews previews in the widget picker. */
    public static boolean enableGeneratedPreviews() { return true; }

    /** Enables widget suggestions in widget picker to be displayed in categories. */
    public static boolean enableCategorizedWidgetSuggestions() { return true; }

    /** Enable the ability to generate monochromatic icons, if it is not provided by the app. */
    public static boolean forceMonochromeAppIcons() { return true; }

    /**
     * When adding app widget through config activity, directly add it to workspace to reduce
     * flicker.
     */
    public static boolean enableAddAppWidgetViaConfigActivityV2() { return true; }

    /** Use an activity for home screen overlay. */
    public static boolean useActivityOverlay() { return true; }

    /** Keep items in place when migrating to a bigger grid. */
    public static boolean enableGridMigrationFix() { return true; }

    /** Using only the most recent workspace when restoring to avoid confusion. */
    public static boolean enableNarrowGridRestore() { return true; }

    /** Enables the Home gesture animation. */
    public static boolean enableScalingRevealHomeAnimation() { return true; }

    /** Enables an add button in the widget picker. */
    public static boolean enableWidgetTapToAdd() { return true; }

    /** Enables rewritten version of TaskThumbnailViews in Overview. */
    public static boolean enableRefactorTaskThumbnail() { return true; }

    /** Enables additional handling for delayed mid-gesture callbacks. */
    public static boolean enableHandleDelayedGestureCallbacks() { return true; }

    /** Enables fallback recents opening inside of a window instead of an activity. */
    public static boolean enableFallbackOverviewInWindow() { return true; }

    /** Enables smartspace as a widget. */
    public static boolean enableSmartspaceAsAWidget() { return true; }

    /** Enables smartspace removal toggle. */
    public static boolean enableSmartspaceRemovalToggle() { return true; }

    /** Enables custom home animations for non-running tasks. */
    public static boolean enableAdditionalHomeAnimations() { return true; }

    /** Enables folders in all apps. */
    public static boolean enabledFoldersInAllApps() { return true; }

    /** Replace hybrid hotseat app predictions with strictly Recent Apps. */
    public static boolean enableRecentsInTaskbar() { return true; }

    /** Adds Extras to first screen broadcast for archived apps. */
    public static boolean enableFirstScreenBroadcastArchivingExtras() { return true; }

    /** Search bar persists at the bottom of the screen across Launcher states. */
    public static boolean floatingSearchBar() { return true; }

    // ---- launcher_search.aconfig (namespace: launcher_search) ----

    /** Enables all Launcher features associated with private space. */
    public static boolean enablePrivateSpace() { return true; }

    /** This flag enables the animation of the Private Space container. */
    public static boolean privateSpaceAnimation() { return true; }

    /** Enables showing system apps separate in Private Space container. */
    public static boolean privateSpaceSysAppsSeparation() { return true; }

    /** Enables addition of App Installer button in Private Space container. */
    public static boolean privateSpaceAppInstallerButton() { return true; }

    /** Disables accessibility drag for Private Space Apps. */
    public static boolean privateSpaceRestrictAccessibilityDrag() { return true; }

    /** Disables drag and drop for Private Space Items. */
    public static boolean privateSpaceRestrictItemDrag() { return true; }

    /** Enables the floating mask view as part of the Private Space animation. */
    public static boolean privateSpaceAddFloatingMaskView() { return true; }
}
