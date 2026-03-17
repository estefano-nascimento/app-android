package com.tekartik.sqflite.operation;

import com.google.firebase.messaging.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class BatchOperation extends BaseOperation {
    public final Map<String, Object> ColorUtilsCompanion;
    public final boolean IsEnabledMessage;
    public final BatchOperationResult IsEnabledMessageCompanion = new BatchOperationResult();

    public BatchOperation(Map<String, Object> map, boolean z) {
        this.ColorUtilsCompanion = map;
        this.IsEnabledMessage = z;
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public final String Messages_gKt() {
        return (String) this.ColorUtilsCompanion.get("method");
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public final <T> T IsEnabledMessage(String str) {
        return (T) this.ColorUtilsCompanion.get(str);
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public final boolean ColorUtils(String str) {
        return this.ColorUtilsCompanion.containsKey(str);
    }

    public final Map<String, Object> WakelockPlusApi() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("code", this.IsEnabledMessageCompanion.IsEnabledMessage);
        map2.put("message", this.IsEnabledMessageCompanion.IsEnabledMessageCompanion);
        map2.put("data", this.IsEnabledMessageCompanion.FlutterError);
        map.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, map2);
        return map;
    }

    public class BatchOperationResult implements OperationResult {
        public Object ColorUtilsCompanion;
        public Object FlutterError;
        public String IsEnabledMessage;
        public String IsEnabledMessageCompanion;

        public BatchOperationResult() {
        }

        @Override // com.tekartik.sqflite.operation.OperationResult
        public final void FlutterError(Object obj) {
            this.ColorUtilsCompanion = obj;
        }

        @Override // com.tekartik.sqflite.operation.OperationResult
        public final void IsEnabledMessageCompanion(String str, String str2, Object obj) {
            this.IsEnabledMessage = str;
            this.IsEnabledMessageCompanion = str2;
            this.FlutterError = obj;
        }
    }

    @Override // com.tekartik.sqflite.operation.BaseOperation, com.tekartik.sqflite.operation.BaseReadOperation
    public final OperationResult FlutterError() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // com.tekartik.sqflite.operation.BaseReadOperation, com.tekartik.sqflite.operation.Operation
    public final boolean ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }
}
