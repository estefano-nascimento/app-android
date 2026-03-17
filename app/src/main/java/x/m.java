package x;

import android.content.pm.PackageInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends Lambda implements Function1<PackageInfo, Boolean> {
    public final /* synthetic */ l ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(PackageInfo packageInfo) {
        PackageInfo packageInfo2 = packageInfo;
        Intrinsics.checkNotNullParameter(packageInfo2, "");
        return Boolean.valueOf(l.ColorUtilsCompanion(packageInfo2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(l lVar) {
        super(1);
        this.ColorUtils = lVar;
    }
}
