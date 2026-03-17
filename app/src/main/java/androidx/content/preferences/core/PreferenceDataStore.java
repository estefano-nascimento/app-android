package androidx.content.preferences.core;

import androidx.content.core.DataStore;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\n\u001a\u00020\u00022'\u0010\u0003\u001a#\b\u0001\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/datastore/preferences/core/PreferenceDataStore;", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "p0", "<init>", "(Landroidx/datastore/core/DataStore;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/Flow;", "ColorUtilsCompanion", "()Lkotlinx/coroutines/flow/Flow;", "FlutterError", "ColorUtils", "Landroidx/datastore/core/DataStore;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PreferenceDataStore implements DataStore<Preferences> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final DataStore<Preferences> IsEnabledMessage;

    public PreferenceDataStore(DataStore<Preferences> dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "");
        this.IsEnabledMessage = dataStore;
    }

    @Override // androidx.content.core.DataStore
    public final Object IsEnabledMessage(Function2<? super Preferences, ? super Continuation<? super Preferences>, ? extends Object> function2, Continuation<? super Preferences> continuation) {
        return this.IsEnabledMessage.IsEnabledMessage(new PreferenceDataStore$updateData$2(function2, null), continuation);
    }

    @Override // androidx.content.core.DataStore
    public final Flow<Preferences> ColorUtilsCompanion() {
        return this.IsEnabledMessage.ColorUtilsCompanion();
    }
}
