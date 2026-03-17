package com.tekartik.sqflite.operation;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes10.dex */
public class MethodCallOperation extends BaseOperation {
    public final MethodCall IsEnabledMessage;
    public final Result IsEnabledMessageCompanion;

    public MethodCallOperation(MethodCall methodCall, MethodChannel.Result result) {
        this.IsEnabledMessage = methodCall;
        this.IsEnabledMessageCompanion = new Result(result);
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public final String Messages_gKt() {
        return this.IsEnabledMessage.method;
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public final <T> T IsEnabledMessage(String str) {
        return (T) this.IsEnabledMessage.argument(str);
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public final boolean ColorUtils(String str) {
        return this.IsEnabledMessage.hasArgument(str);
    }

    class Result implements OperationResult {
        final MethodChannel.Result ColorUtils;

        Result(MethodChannel.Result result) {
            this.ColorUtils = result;
        }

        @Override // com.tekartik.sqflite.operation.OperationResult
        public final void FlutterError(Object obj) {
            this.ColorUtils.success(obj);
        }

        @Override // com.tekartik.sqflite.operation.OperationResult
        public final void IsEnabledMessageCompanion(String str, String str2, Object obj) {
            this.ColorUtils.error(str, str2, obj);
        }
    }

    @Override // com.tekartik.sqflite.operation.BaseOperation, com.tekartik.sqflite.operation.BaseReadOperation
    public final OperationResult FlutterError() {
        return this.IsEnabledMessageCompanion;
    }
}
