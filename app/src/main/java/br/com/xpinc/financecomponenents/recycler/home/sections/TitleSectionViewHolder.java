package br.com.xpinc.financecomponenents.recycler.home.sections;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.recycler.home.model.TitleSection;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/sections/TitleSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/typography/SomaTextView;", "p0", "<init>", "(Lcom/xpinc/soma/typography/SomaTextView;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/TitleSection;", "", "FlutterError", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/TitleSection;)V", "ColorUtils", "Lcom/xpinc/soma/typography/SomaTextView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TitleSectionViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final SomaTextView ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleSectionViewHolder(SomaTextView somaTextView) {
        super(somaTextView);
        Intrinsics.checkNotNullParameter(somaTextView, "");
        this.ColorUtils = somaTextView;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/sections/TitleSectionViewHolder$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/financecomponenents/recycler/home/sections/TitleSectionViewHolder;", "IsEnabledMessage", "(Landroid/content/Context;)Lbr/com/xpinc/financecomponenents/recycler/home/sections/TitleSectionViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static TitleSectionViewHolder IsEnabledMessage(Context p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            TitleSectionViewHolder titleSectionViewHolder = new TitleSectionViewHolder(new SomaTextView(new ContextThemeWrapper(p0, R.style.ArtificialStackFrames), null, 0, 6, null));
            int i2 = IsEnabledMessageCompanion + 39;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return titleSectionViewHolder;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void FlutterError(TitleSection p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaTextView somaTextView = this.ColorUtils;
        somaTextView.setText(p0.getTitle());
        somaTextView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        int dimensionPixelOffset = somaTextView.getResources().getDimensionPixelOffset(R.dimen.FlutterError);
        somaTextView.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        TextViewCompat.FlutterError(somaTextView, p0.getStyle());
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    static {
        int i = ColorUtilsCompanion + 105;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
