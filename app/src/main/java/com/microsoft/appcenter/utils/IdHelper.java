package com.microsoft.appcenter.utils;

import com.microsoft.appcenter.utils.storage.StorageHelper;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public class IdHelper {
    public static UUID ColorUtils() {
        try {
            return UUID.fromString(StorageHelper.PreferencesStorage.IsEnabledMessageCompanion("installId", ""));
        } catch (Exception unused) {
            AppCenterLog.ToggleMessage();
            UUID uuidIsEnabledMessageCompanion = UUIDUtils.IsEnabledMessageCompanion();
            StorageHelper.PreferencesStorage.ColorUtilsCompanion("installId", uuidIsEnabledMessageCompanion.toString());
            return uuidIsEnabledMessageCompanion;
        }
    }
}
