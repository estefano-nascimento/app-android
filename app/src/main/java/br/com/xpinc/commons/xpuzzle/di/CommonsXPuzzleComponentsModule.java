package br.com.xpinc.commons.xpuzzle.di;

import br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.CollectionShortcutsRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.CollectionSomaAvatarSquareRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.CollectionSomaCardRecommendationRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.IllustrationRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaButtonRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardImageViewRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardProductRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaDialogRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaTextRenderer;
import br.com.xpinc.commons.xpuzzle.components.renderer.VerticalSpacingViewRenderer;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ElementsIntoSet;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/di/CommonsXPuzzleComponentsModule;", "", "<init>", "()V", "", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "IsEnabledMessage", "()Ljava/util/Set;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CommonsXPuzzleComponentsModule {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @CommonsXPuzzleRegisterRenderer
    @Provides
    @ElementsIntoSet
    @Singleton
    public final Set<ViewRenderer<?>> IsEnabledMessage() {
        int i = 2 % 2;
        Set<ViewRenderer<?>> of = SetsKt.setOf((Object[]) new ViewRenderer[]{new SomaCardTextViewRenderer(), new VerticalSpacingViewRenderer(), new SomaCardImageViewRenderer(), new CollectionShortcutsRenderer(), new SomaTextRenderer(), new ImageCellItemRenderer(), new SomaCellItemRenderer(), new SomaLinkTextButtonRenderer(), new SomaCardProductRenderer(), new SomaDialogRenderer(), new CollectionServicesRenderer(), new SomaCellRenderer(), new SomaBannerImageRenderer(), new CollectionSomaAvatarSquareRenderer(), new SomaButtonRenderer(), new CollectionSomaCardRecommendationRenderer(), new IllustrationRenderer()});
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 56 / 0;
        }
        return of;
    }
}
