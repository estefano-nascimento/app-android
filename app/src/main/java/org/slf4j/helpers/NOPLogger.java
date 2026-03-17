package org.slf4j.helpers;

/* JADX INFO: loaded from: classes5.dex */
public class NOPLogger extends MarkerIgnoringBase {
    public static final NOPLogger ColorUtils = new NOPLogger();

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str) {
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str, Object obj) {
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str, Throwable th) {
    }

    @Override // org.slf4j.Logger
    public final void ColorUtilsCompanion(String str) {
    }

    @Override // org.slf4j.Logger
    public final void ColorUtilsCompanion(String str, Object obj) {
    }

    @Override // org.slf4j.Logger
    public final void ColorUtilsCompanion(String str, Object... objArr) {
    }

    @Override // org.slf4j.Logger
    public final void FlutterError(String str) {
    }

    @Override // org.slf4j.Logger
    public final void FlutterError(String str, Object obj) {
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str) {
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str, Object obj) {
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str, Object... objArr) {
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessageCompanion(String str, Object obj) {
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessageCompanion(String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessageCompanion(String str, Throwable th) {
    }

    protected NOPLogger() {
    }

    @Override // org.slf4j.helpers.MarkerIgnoringBase, org.slf4j.helpers.NamedLoggerBase, org.slf4j.Logger
    public final String IsEnabledMessageCompanion() {
        return "NOP";
    }
}
