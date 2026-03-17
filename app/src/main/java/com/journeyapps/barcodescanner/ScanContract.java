package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.view.result.contract.ActivityResultContract;
import com.google.zxing.client.android.Intents;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class ScanContract extends ActivityResultContract<ScanOptions, ScanIntentResult> {
    @Override // androidx.view.result.contract.ActivityResultContract
    public final /* synthetic */ Intent ColorUtilsCompanion(Context context, ScanOptions scanOptions) {
        ScanOptions scanOptions2 = scanOptions;
        if (scanOptions2.IsEnabledMessageCompanion == null) {
            scanOptions2.IsEnabledMessageCompanion = CaptureActivity.class;
        }
        Intent intent = new Intent(context, scanOptions2.IsEnabledMessageCompanion);
        intent.setAction(Intents.Scan.ACTION);
        if (scanOptions2.ColorUtils != null) {
            StringBuilder sb = new StringBuilder();
            for (String str : scanOptions2.ColorUtils) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(str);
            }
            intent.putExtra(Intents.Scan.FORMATS, sb.toString());
        }
        intent.addFlags(67108864);
        intent.addFlags(524288);
        for (Map.Entry<String, Object> entry : scanOptions2.WakelockPlusApiCompanion.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                intent.putExtra(key, (Integer) value);
            } else if (value instanceof Long) {
                intent.putExtra(key, (Long) value);
            } else if (value instanceof Boolean) {
                intent.putExtra(key, (Boolean) value);
            } else if (value instanceof Double) {
                intent.putExtra(key, (Double) value);
            } else if (value instanceof Float) {
                intent.putExtra(key, (Float) value);
            } else if (value instanceof Bundle) {
                intent.putExtra(key, (Bundle) value);
            } else if (value instanceof int[]) {
                intent.putExtra(key, (int[]) value);
            } else if (value instanceof long[]) {
                intent.putExtra(key, (long[]) value);
            } else if (value instanceof boolean[]) {
                intent.putExtra(key, (boolean[]) value);
            } else if (value instanceof double[]) {
                intent.putExtra(key, (double[]) value);
            } else if (value instanceof float[]) {
                intent.putExtra(key, (float[]) value);
            } else if (value instanceof String[]) {
                intent.putExtra(key, (String[]) value);
            } else {
                intent.putExtra(key, value.toString());
            }
        }
        return intent;
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    public final /* synthetic */ ScanIntentResult ColorUtils(int i, Intent intent) {
        return ScanIntentResult.FlutterError(i, intent);
    }
}
