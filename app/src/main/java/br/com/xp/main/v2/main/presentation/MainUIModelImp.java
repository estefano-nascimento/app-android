package br.com.xp.main.v2.main.presentation;

import android.content.res.Resources;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/MainUIModelImp;", "Lbr/com/xp/main/v2/main/presentation/MainUIModel;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "IsEnabledMessage", "Landroid/content/res/Resources;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MainUIModelImp implements MainUIModel {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Resources FlutterError;

    @Inject
    public MainUIModelImp(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.FlutterError = resources;
    }
}
