package com.journeyapps.barcodescanner;

import android.content.Intent;
import com.google.zxing.client.android.Intents;

/* JADX INFO: loaded from: classes10.dex */
public final class ScanIntentResult {
    private final String ColorUtils;
    private final String ColorUtilsCompanion;
    private final String FlutterError;
    private final Integer IsEnabledMessage;
    private final String IsEnabledMessageCompanion;
    private final byte[] Messages_gKt;
    private final Intent WakelockPlusApiCompanion;

    ScanIntentResult() {
        this(null, null, null, null, null, null, null);
    }

    private ScanIntentResult(Intent intent) {
        this(null, null, null, null, null, null, intent);
    }

    private ScanIntentResult(String str, String str2, byte[] bArr, Integer num, String str3, String str4, Intent intent) {
        this.FlutterError = str;
        this.ColorUtilsCompanion = str2;
        this.Messages_gKt = bArr;
        this.IsEnabledMessage = num;
        this.ColorUtils = str3;
        this.IsEnabledMessageCompanion = str4;
        this.WakelockPlusApiCompanion = intent;
    }

    public final String toString() {
        byte[] bArr = this.Messages_gKt;
        int length = bArr == null ? 0 : bArr.length;
        StringBuilder sb = new StringBuilder("Format: ");
        sb.append(this.ColorUtilsCompanion);
        sb.append("\nContents: ");
        sb.append(this.FlutterError);
        sb.append("\nRaw bytes: (");
        sb.append(length);
        sb.append(" bytes)\nOrientation: ");
        sb.append(this.IsEnabledMessage);
        sb.append("\nEC level: ");
        sb.append(this.ColorUtils);
        sb.append("\nBarcode image: ");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("\nOriginal intent: ");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append('\n');
        return sb.toString();
    }

    public static ScanIntentResult FlutterError(int i, Intent intent) {
        if (i == -1) {
            String stringExtra = intent.getStringExtra(Intents.Scan.RESULT);
            String stringExtra2 = intent.getStringExtra(Intents.Scan.RESULT_FORMAT);
            byte[] byteArrayExtra = intent.getByteArrayExtra(Intents.Scan.RESULT_BYTES);
            int intExtra = intent.getIntExtra(Intents.Scan.RESULT_ORIENTATION, Integer.MIN_VALUE);
            return new ScanIntentResult(stringExtra, stringExtra2, byteArrayExtra, intExtra == Integer.MIN_VALUE ? null : Integer.valueOf(intExtra), intent.getStringExtra(Intents.Scan.RESULT_ERROR_CORRECTION_LEVEL), intent.getStringExtra(Intents.Scan.RESULT_BARCODE_IMAGE_PATH), intent);
        }
        return new ScanIntentResult(intent);
    }
}
