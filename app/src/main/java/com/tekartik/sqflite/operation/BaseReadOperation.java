package com.tekartik.sqflite.operation;

import com.tekartik.sqflite.SqlCommand;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public abstract class BaseReadOperation implements Operation {
    protected abstract OperationResult FlutterError();

    @Override // com.tekartik.sqflite.operation.Operation
    public final Integer IsEnabledMessage() {
        return (Integer) IsEnabledMessage("transactionId");
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public final boolean ToggleMessageCompanion() {
        return ColorUtils("transactionId") && ((Integer) IsEnabledMessage("transactionId")) == null;
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public final SqlCommand IsEnabledMessageCompanion() {
        return new SqlCommand((String) IsEnabledMessage("sql"), (List) IsEnabledMessage("arguments"));
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public final Boolean ColorUtils() {
        Object objIsEnabledMessage = IsEnabledMessage("inTransaction");
        if (objIsEnabledMessage instanceof Boolean) {
            return (Boolean) objIsEnabledMessage;
        }
        return null;
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public boolean ColorUtilsCompanion() {
        return Boolean.TRUE.equals(IsEnabledMessage("noResult"));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Messages_gKt());
        sb.append(" ");
        sb.append((String) IsEnabledMessage("sql"));
        sb.append(" ");
        sb.append((List) IsEnabledMessage("arguments"));
        return sb.toString();
    }
}
