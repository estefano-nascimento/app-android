package br.com.xpinc.stock.home.content.presentation.view.adapter;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.home.content.R;
import br.com.xpinc.stock.home.content.databinding.ContentItemBinding;
import br.com.xpinc.stock.home.content.presentation.model.ContentItemUiModel;
import com.dynatrace.android.callback.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import com.xpinc.soma.cards.somacardimage.SomaCardImageSM;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u000b\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/squareup/picasso/Target;", "Lbr/com/xpinc/stock/home/content/databinding/ContentItemBinding;", "p0", "Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemClickListener;", "p1", "<init>", "(Lbr/com/xpinc/stock/home/content/databinding/ContentItemBinding;Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemClickListener;)V", "Lbr/com/xpinc/stock/home/content/presentation/model/ContentItemUiModel;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/home/content/presentation/model/ContentItemUiModel;)V", "Landroid/graphics/Bitmap;", "Lcom/squareup/picasso/Picasso$LoadedFrom;", "IsEnabledMessage", "(Landroid/graphics/Bitmap;)V", "Ljava/lang/Exception;", "Landroid/graphics/drawable/Drawable;", "(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V", "FlutterError", "(Landroid/graphics/drawable/Drawable;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/home/content/databinding/ContentItemBinding;", "ColorUtils", "Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemClickListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ContentItemViewHolder extends RecyclerView.ViewHolder implements Target {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ContentItemClickListener ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ContentItemBinding FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentItemViewHolder(ContentItemBinding contentItemBinding, ContentItemClickListener contentItemClickListener) {
        super(contentItemBinding.IsEnabledMessage());
        Intrinsics.checkNotNullParameter(contentItemBinding, "");
        Intrinsics.checkNotNullParameter(contentItemClickListener, "");
        this.FlutterError = contentItemBinding;
        this.ColorUtils = contentItemClickListener;
    }

    private static final void IsEnabledMessage(ContentItemViewHolder contentItemViewHolder, ContentItemUiModel contentItemUiModel) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(contentItemViewHolder, "");
            Intrinsics.checkNotNullParameter(contentItemUiModel, "");
            contentItemViewHolder.ColorUtils.ColorUtilsCompanion(contentItemUiModel.getUrl(), contentItemUiModel.getTitle());
        } else {
            Intrinsics.checkNotNullParameter(contentItemViewHolder, "");
            Intrinsics.checkNotNullParameter(contentItemUiModel, "");
            contentItemViewHolder.ColorUtils.ColorUtilsCompanion(contentItemUiModel.getUrl(), contentItemUiModel.getTitle());
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(final ContentItemUiModel p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaCardImageSM somaCardImageSM = this.FlutterError.ColorUtilsCompanion;
        somaCardImageSM.setContent(p0.getDescription());
        somaCardImageSM.setTitle(p0.getTitle());
        somaCardImageSM.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.home.content.presentation.view.adapter.ContentItemViewHolder$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ContentItemViewHolder contentItemViewHolder = this.ColorUtilsCompanion;
                if (i4 == 0) {
                    ContentItemViewHolder.IsEnabledMessage(contentItemViewHolder, p0, view);
                    return;
                }
                ContentItemViewHolder.IsEnabledMessage(contentItemViewHolder, p0, view);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Picasso.IsEnabledMessage().ColorUtils(p0.getImageUrl()).ColorUtils(R.drawable.IsEnabledMessage).IsEnabledMessage(R.drawable.IsEnabledMessage).IsEnabledMessage(this);
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.squareup.picasso.Target
    public final void IsEnabledMessage(Bitmap bitmap) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.ColorUtilsCompanion.setImageBitmap(bitmap);
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.squareup.picasso.Target
    public final void IsEnabledMessageCompanion(Exception p0, Drawable p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.ColorUtilsCompanion.setImageDrawable(p1);
            return;
        }
        this.FlutterError.ColorUtilsCompanion.setImageDrawable(p1);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.squareup.picasso.Target
    public final void FlutterError(Drawable p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.ColorUtilsCompanion.setImageDrawable(p0);
        int i4 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void FlutterError(ContentItemViewHolder contentItemViewHolder, ContentItemUiModel contentItemUiModel, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(contentItemViewHolder, contentItemUiModel);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(ContentItemViewHolder contentItemViewHolder, ContentItemUiModel contentItemUiModel, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(contentItemViewHolder, contentItemUiModel, view);
        int i4 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
