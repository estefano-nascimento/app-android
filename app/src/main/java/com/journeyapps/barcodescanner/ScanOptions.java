package com.journeyapps.barcodescanner;

import com.google.zxing.integration.android.IntentIntegrator;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class ScanOptions {
    Collection<String> ColorUtils;
    Class<?> IsEnabledMessageCompanion;
    final Map<String, Object> WakelockPlusApiCompanion = new HashMap(3);
    public static final Collection<String> IsEnabledMessage = Collections.unmodifiableList(Arrays.asList(IntentIntegrator.UPC_A, IntentIntegrator.UPC_E, IntentIntegrator.EAN_8, IntentIntegrator.EAN_13, IntentIntegrator.RSS_14));
    public static final Collection<String> FlutterError = Collections.unmodifiableList(Arrays.asList(IntentIntegrator.UPC_A, IntentIntegrator.UPC_E, IntentIntegrator.EAN_8, IntentIntegrator.EAN_13, IntentIntegrator.RSS_14, IntentIntegrator.CODE_39, IntentIntegrator.CODE_93, IntentIntegrator.CODE_128, IntentIntegrator.ITF, IntentIntegrator.RSS_14, IntentIntegrator.RSS_EXPANDED));
    public static final Collection<String> ColorUtilsCompanion = null;
}
