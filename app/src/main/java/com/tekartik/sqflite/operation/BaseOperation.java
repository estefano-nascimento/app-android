package com.tekartik.sqflite.operation;

/* JADX INFO: loaded from: classes10.dex */
public abstract class BaseOperation extends BaseReadOperation {
    @Override // com.tekartik.sqflite.operation.BaseReadOperation
    protected abstract OperationResult FlutterError();

    @Override // com.tekartik.sqflite.operation.OperationResult
    public final void FlutterError(Object obj) {
        FlutterError().FlutterError(obj);
    }

    @Override // com.tekartik.sqflite.operation.OperationResult
    public final void IsEnabledMessageCompanion(String str, String str2, Object obj) {
        FlutterError().IsEnabledMessageCompanion(str, str2, obj);
    }
}
