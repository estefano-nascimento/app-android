package br.com.xpinc.acquisition.widgets.pdf.presentation.mapper;

import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.widgets.pdf.presentation.model.PdfViewerWidgetVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/presentation/mapper/PdfViewerPresentationMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetVO;", "<init>", "()V", "p0", "ColorUtilsCompanion", "([B)Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerPresentationMapper implements IMapper<byte[], PdfViewerWidgetVO> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public PdfViewerPresentationMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ PdfViewerWidgetVO map(byte[] bArr) {
        PdfViewerWidgetVO pdfViewerWidgetVOColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        byte[] bArr2 = bArr;
        if (i2 % 2 != 0) {
            pdfViewerWidgetVOColorUtilsCompanion = ColorUtilsCompanion(bArr2);
            int i3 = 84 / 0;
        } else {
            pdfViewerWidgetVOColorUtilsCompanion = ColorUtilsCompanion(bArr2);
        }
        int i4 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerWidgetVOColorUtilsCompanion;
    }

    public static PdfViewerWidgetVO ColorUtilsCompanion(byte[] p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PdfViewerWidgetVO pdfViewerWidgetVO = new PdfViewerWidgetVO(p0);
        int i2 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return pdfViewerWidgetVO;
        }
        throw null;
    }
}
