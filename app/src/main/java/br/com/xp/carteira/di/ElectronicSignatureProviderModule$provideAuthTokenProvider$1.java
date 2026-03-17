package br.com.xp.carteira.di;

import androidx.fragment.app.FragmentManager;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.signature.modal.presentation.SignatureView;
import br.com.xpinc.mobile.commons.signatureprovider.SignatureProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/carteira/di/ElectronicSignatureProviderModule$provideAuthTokenProvider$1;", "Lbr/com/xpinc/mobile/commons/signatureprovider/SignatureProvider;", "Landroidx/fragment/app/FragmentManager;", "p0", "Lkotlin/Function1;", "", "", "", "p1", "IsEnabledMessageCompanion", "(Landroidx/fragment/app/FragmentManager;Lkotlin/jvm/functions/Function1;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ElectronicSignatureProviderModule$provideAuthTokenProvider$1 implements SignatureProvider {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    final /* synthetic */ SignatureView IsEnabledMessageCompanion;

    ElectronicSignatureProviderModule$provideAuthTokenProvider$1(SignatureView signatureView) {
        this.IsEnabledMessageCompanion = signatureView;
    }

    private static final Unit ColorUtilsCompanion(Function1 function1, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(list, "");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = IsEnabledMessage + 79;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                arrayList.add(((Key) it.next()).getId());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            arrayList.add(((Key) it.next()).getId());
        }
        function1.invoke(arrayList);
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.mobile.commons.signatureprovider.SignatureProvider
    public final void IsEnabledMessageCompanion(FragmentManager p0, final Function1<? super List<String>, Unit> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xp.carteira.di.ElectronicSignatureProviderModule$provideAuthTokenProvider$1$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 33;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM81$r8$lambda$m9FzwDWpBEy6rTfJHO8Ug35Zew = ElectronicSignatureProviderModule$provideAuthTokenProvider$1.m81$r8$lambda$m9FzwDWpBEy6rTfJHO8Ug35Zew(p1, (List) obj);
                int i5 = IsEnabledMessage + 73;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitM81$r8$lambda$m9FzwDWpBEy6rTfJHO8Ug35Zew;
                }
                throw null;
            }
        }).show(p0, "");
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 38 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$m9FzwDWp-BEy6rTfJHO8Ug35Zew, reason: not valid java name */
    public static /* synthetic */ Unit m81$r8$lambda$m9FzwDWpBEy6rTfJHO8Ug35Zew(Function1 function1, List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(function1, list);
        }
        ColorUtilsCompanion(function1, list);
        throw null;
    }
}
