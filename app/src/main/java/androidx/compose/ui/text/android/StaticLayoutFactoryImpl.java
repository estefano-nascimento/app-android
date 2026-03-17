package androidx.compose.ui.text.android;

import android.text.StaticLayout;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bb\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/android/StaticLayoutFactoryImpl;", "", "Landroidx/compose/ui/text/android/StaticLayoutParams;", "p0", "Landroid/text/StaticLayout;", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/android/StaticLayoutParams;)Landroid/text/StaticLayout;", "", "p1", "IsEnabledMessage", "(Landroid/text/StaticLayout;Z)Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
interface StaticLayoutFactoryImpl {
    StaticLayout ColorUtilsCompanion(StaticLayoutParams p0);

    boolean IsEnabledMessage(StaticLayout p0, boolean p1);
}
