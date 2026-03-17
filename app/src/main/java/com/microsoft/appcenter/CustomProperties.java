package com.microsoft.appcenter;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public class CustomProperties {
    private static final Pattern ColorUtilsCompanion = Pattern.compile("^[a-zA-Z][a-zA-Z0-9]*$");
    private final Map<String, Object> ColorUtils = new HashMap();
}
