package com.xpinc.soma.textfield;

import android.text.Editable;
import android.text.TextWatcher;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0006\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000e\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\r"}, d2 = {"Lcom/xpinc/soma/textfield/SomaCurrencyEditText$generalWatcher$1;", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "p0", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "p1", "p2", "p3", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "onTextChanged"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCurrencyEditText$generalWatcher$1 implements TextWatcher {
    final /* synthetic */ SomaCurrencyEditText FlutterError;

    SomaCurrencyEditText$generalWatcher$1(SomaCurrencyEditText somaCurrencyEditText) {
        this.FlutterError = somaCurrencyEditText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable p0) {
        final SomaCurrencyEditText somaCurrencyEditText = this.FlutterError;
        SomaCurrencyEditText.IsEnabledMessageCompanion(somaCurrencyEditText, this, new Function0() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$generalWatcher$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCurrencyEditText$generalWatcher$1.IsEnabledMessage(somaCurrencyEditText);
            }
        });
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
        final String strValueOf = String.valueOf(p0);
        final SomaCurrencyEditText somaCurrencyEditText = this.FlutterError;
        SomaCurrencyEditText.IsEnabledMessageCompanion(somaCurrencyEditText, this, new Function0() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$generalWatcher$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCurrencyEditText$generalWatcher$1.ColorUtilsCompanion(somaCurrencyEditText, strValueOf);
            }
        });
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
        final SomaCurrencyEditText somaCurrencyEditText = this.FlutterError;
        SomaCurrencyEditText.IsEnabledMessageCompanion(somaCurrencyEditText, this, new Function0() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$generalWatcher$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCurrencyEditText$generalWatcher$1.IsEnabledMessageCompanion(somaCurrencyEditText);
            }
        });
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaCurrencyEditText somaCurrencyEditText) {
        Intrinsics.checkNotNullParameter(somaCurrencyEditText, "");
        Iterator it = CollectionsKt.sortedWith(somaCurrencyEditText.WakelockPlusApiCompanionExternalSyntheticLambda0, new Comparator() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$generalWatcher$1$onTextChanged$lambda$10$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((WatcherHandler) t).IsEnabledMessage().IsEnabledMessage), Integer.valueOf(((WatcherHandler) t2).IsEnabledMessage().IsEnabledMessage));
            }
        }).iterator();
        while (it.hasNext()) {
            ((WatcherHandler) it.next()).IsEnabledMessageCompanion(somaCurrencyEditText);
        }
        Iterator it2 = CollectionsKt.sortedWith(somaCurrencyEditText.IsEnabledMessageCompanion, new Comparator() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$generalWatcher$1$onTextChanged$lambda$10$$inlined$sortedBy$2
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((WatcherHandler) t).IsEnabledMessage().IsEnabledMessage), Integer.valueOf(((WatcherHandler) t2).IsEnabledMessage().IsEnabledMessage));
            }
        }).iterator();
        while (it2.hasNext()) {
            SomaCurrencyEditText.ColorUtils(somaCurrencyEditText, (WatcherHandler) it2.next());
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaCurrencyEditText somaCurrencyEditText, String str) {
        Intrinsics.checkNotNullParameter(somaCurrencyEditText, "");
        Intrinsics.checkNotNullParameter(str, "");
        Iterator it = CollectionsKt.sortedWith(somaCurrencyEditText.WakelockPlusApiCompanionExternalSyntheticLambda0, new Comparator() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$generalWatcher$1$beforeTextChanged$lambda$5$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((WatcherHandler) t).IsEnabledMessage().IsEnabledMessage), Integer.valueOf(((WatcherHandler) t2).IsEnabledMessage().IsEnabledMessage));
            }
        }).iterator();
        while (it.hasNext()) {
            ((WatcherHandler) it.next()).ColorUtils(str, somaCurrencyEditText);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaCurrencyEditText somaCurrencyEditText) {
        Intrinsics.checkNotNullParameter(somaCurrencyEditText, "");
        Iterator it = CollectionsKt.sortedWith(somaCurrencyEditText.WakelockPlusApiCompanionExternalSyntheticLambda0, new Comparator() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$generalWatcher$1$afterTextChanged$lambda$2$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((WatcherHandler) t).IsEnabledMessage().IsEnabledMessage), Integer.valueOf(((WatcherHandler) t2).IsEnabledMessage().IsEnabledMessage));
            }
        }).iterator();
        while (it.hasNext()) {
            ((WatcherHandler) it.next()).FlutterError(somaCurrencyEditText);
        }
        return Unit.INSTANCE;
    }
}
