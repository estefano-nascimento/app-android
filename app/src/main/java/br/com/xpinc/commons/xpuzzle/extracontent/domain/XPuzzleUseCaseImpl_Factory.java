package br.com.xpinc.commons.xpuzzle.extracontent.domain;

import br.com.xpinc.commons.xpuzzle.extracontent.data.ExtraContentRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class XPuzzleUseCaseImpl_Factory implements Factory<XPuzzleUseCaseImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<ExtraContentRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XPuzzleUseCaseImpl xPuzzleUseCaseImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPuzzleUseCaseImplColorUtilsCompanion;
    }

    private XPuzzleUseCaseImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        XPuzzleUseCaseImpl xPuzzleUseCaseImpl = new XPuzzleUseCaseImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return xPuzzleUseCaseImpl;
    }
}
