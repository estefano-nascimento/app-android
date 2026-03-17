package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicVideoContentView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.VideoContentVO;
import br.com.xp.dynamic.databinding.ViewDynamicVideoContentBinding;
import br.com.xp.dynamic.domain.ActionVideoControl;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/VideoContentViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/VideoContentViewHolder;", "Lbr/com/xp/dynamic/domain/ActionVideoControl;", "actionFeedControl", "<init>", "(Lbr/com/xp/dynamic/domain/ActionVideoControl;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/VideoContentViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/VideoContentViewHolder;", "Lbr/com/xp/dynamic/domain/ActionVideoControl;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VideoContentViewRenderer extends ViewRenderer<VideoContentViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ActionVideoControl actionFeedControl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoContentViewRenderer(ActionVideoControl actionVideoControl) {
        super(DynamicComponent.VIDEOCONTENT.getType());
        Intrinsics.checkNotNullParameter(actionVideoControl, "");
        this.actionFeedControl = actionVideoControl;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (VideoContentViewHolder) viewHolder, z, i);
        if (i4 == 0) {
            int i5 = 93 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        VideoContentViewHolder videoContentViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = FlutterError + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return videoContentViewHolderCreateViewHolder;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final VideoContentViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        VideoContentViewHolder videoContentViewHolder = new VideoContentViewHolder(new XPDynamicVideoContentView(context, null, 2, null));
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return videoContentViewHolder;
        }
        throw null;
    }

    public final void bindView(SimpleVO model, VideoContentViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        ViewDynamicVideoContentBinding binding = holder.getItem().getBinding();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) VideoContentVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.VideoContentVO");
        }
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        VideoContentVO videoContentVO = (VideoContentVO) objConvertValue;
        if (i2 % 2 == 0) {
            binding.FlutterError(videoContentVO);
            holder.getItem().getBinding().ColorUtilsCompanion(this.actionFeedControl);
        } else {
            binding.FlutterError(videoContentVO);
            holder.getItem().getBinding().ColorUtilsCompanion(this.actionFeedControl);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
