package com.tekartik.sqflite.operation;

import com.tekartik.sqflite.SqlCommand;

/* JADX INFO: loaded from: classes10.dex */
public interface Operation extends OperationResult {
    Boolean ColorUtils();

    boolean ColorUtils(String str);

    boolean ColorUtilsCompanion();

    Integer IsEnabledMessage();

    <T> T IsEnabledMessage(String str);

    SqlCommand IsEnabledMessageCompanion();

    String Messages_gKt();

    boolean ToggleMessageCompanion();
}
