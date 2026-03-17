package com.github.barteksc.pdfviewer;

import android.graphics.RectF;
import com.github.barteksc.pdfviewer.util.Constants;
import com.github.barteksc.pdfviewer.util.MathUtils;
import com.github.barteksc.pdfviewer.util.Util;
import com.shockwave.pdfium.util.SizeF;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class PagesLoader {
    private int cacheOrder;
    private float pageRelativePartHeight;
    private float pageRelativePartWidth;
    private float partRenderHeight;
    private float partRenderWidth;
    private PDFView pdfView;
    private final int preloadOffset;
    private final RectF thumbnailRect = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
    private float xOffset;
    private float yOffset;

    class Holder {
        int col;
        int row;

        private Holder() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Holder{row=");
            sb.append(this.row);
            sb.append(", col=");
            sb.append(this.col);
            sb.append('}');
            return sb.toString();
        }
    }

    class RenderRange {
        GridSize gridSize;
        Holder leftTop;
        int page = 0;
        Holder rightBottom;

        RenderRange() {
            this.gridSize = new GridSize();
            this.leftTop = new Holder();
            this.rightBottom = new Holder();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RenderRange{page=");
            sb.append(this.page);
            sb.append(", gridSize=");
            sb.append(this.gridSize);
            sb.append(", leftTop=");
            sb.append(this.leftTop);
            sb.append(", rightBottom=");
            sb.append(this.rightBottom);
            sb.append('}');
            return sb.toString();
        }
    }

    class GridSize {
        int cols;
        int rows;

        private GridSize() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("GridSize{rows=");
            sb.append(this.rows);
            sb.append(", cols=");
            sb.append(this.cols);
            sb.append('}');
            return sb.toString();
        }
    }

    PagesLoader(PDFView pDFView) {
        this.pdfView = pDFView;
        this.preloadOffset = Util.FlutterError(pDFView.getContext(), Constants.ColorUtilsCompanion);
    }

    private void getPageColsRows(GridSize gridSize, int i) {
        SizeF pageSize = this.pdfView.pdfFile.getPageSize(i);
        float f = 1.0f / pageSize.ColorUtils;
        float zoom = (Constants.IsEnabledMessage * (1.0f / pageSize.FlutterError)) / this.pdfView.getZoom();
        float zoom2 = (Constants.IsEnabledMessage * f) / this.pdfView.getZoom();
        gridSize.rows = MathUtils.ColorUtils(1.0f / zoom);
        gridSize.cols = MathUtils.ColorUtils(1.0f / zoom2);
    }

    private void calculatePartSize(GridSize gridSize) {
        this.pageRelativePartWidth = 1.0f / gridSize.cols;
        this.pageRelativePartHeight = 1.0f / gridSize.rows;
        this.partRenderWidth = Constants.IsEnabledMessage / this.pageRelativePartWidth;
        this.partRenderHeight = Constants.IsEnabledMessage / this.pageRelativePartHeight;
    }

    private List<RenderRange> getRenderRangeList(float f, float f2, float f3, float f4) {
        float pageOffset;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        int i;
        float f13;
        float f14;
        float f15 = -MathUtils.ColorUtilsCompanion(f);
        float f16 = -MathUtils.ColorUtilsCompanion(f2);
        float f17 = -MathUtils.ColorUtilsCompanion(f3);
        float f18 = -MathUtils.ColorUtilsCompanion(f4);
        float f19 = this.pdfView.isSwipeVertical() ? f16 : f15;
        float f20 = this.pdfView.isSwipeVertical() ? f18 : f17;
        int pageAtOffset = this.pdfView.pdfFile.getPageAtOffset(f19, this.pdfView.getZoom());
        int pageAtOffset2 = this.pdfView.pdfFile.getPageAtOffset(f20, this.pdfView.getZoom());
        LinkedList linkedList = new LinkedList();
        int i2 = pageAtOffset;
        while (i2 <= pageAtOffset2) {
            RenderRange renderRange = new RenderRange();
            renderRange.page = i2;
            if (i2 != pageAtOffset) {
                if (i2 == pageAtOffset2) {
                    pageOffset = this.pdfView.pdfFile.getPageOffset(i2, this.pdfView.getZoom());
                    if (this.pdfView.isSwipeVertical()) {
                        f10 = f15;
                    } else {
                        f10 = pageOffset;
                        pageOffset = f16;
                    }
                    f7 = f10;
                    f6 = f18;
                } else {
                    pageOffset = this.pdfView.pdfFile.getPageOffset(i2, this.pdfView.getZoom());
                    SizeF scaledPageSize = this.pdfView.pdfFile.getScaledPageSize(i2, this.pdfView.getZoom());
                    if (this.pdfView.isSwipeVertical()) {
                        f6 = scaledPageSize.FlutterError + pageOffset;
                        f7 = f15;
                    } else {
                        f5 = scaledPageSize.ColorUtils + pageOffset;
                        f8 = pageOffset;
                        f9 = f5;
                        pageOffset = f16;
                        f6 = f18;
                    }
                }
                f8 = f7;
                f9 = f17;
            } else if ((pageAtOffset2 - pageAtOffset) + 1 == 1) {
                pageOffset = f15;
                f5 = f17;
                f8 = pageOffset;
                f9 = f5;
                pageOffset = f16;
                f6 = f18;
            } else {
                float pageOffset2 = this.pdfView.pdfFile.getPageOffset(i2, this.pdfView.getZoom());
                SizeF scaledPageSize2 = this.pdfView.pdfFile.getScaledPageSize(i2, this.pdfView.getZoom());
                if (this.pdfView.isSwipeVertical()) {
                    f14 = pageOffset2 + scaledPageSize2.FlutterError;
                    f13 = f17;
                } else {
                    f13 = pageOffset2 + scaledPageSize2.ColorUtils;
                    f14 = f18;
                }
                f8 = f15;
                f9 = f13;
                f6 = f14;
                pageOffset = f16;
            }
            getPageColsRows(renderRange.gridSize, renderRange.page);
            float f21 = f15;
            SizeF scaledPageSize3 = this.pdfView.pdfFile.getScaledPageSize(renderRange.page, this.pdfView.getZoom());
            float f22 = scaledPageSize3.FlutterError / renderRange.gridSize.rows;
            float f23 = scaledPageSize3.ColorUtils / renderRange.gridSize.cols;
            float f24 = f16;
            float secondaryPageOffset = this.pdfView.pdfFile.getSecondaryPageOffset(i2, this.pdfView.getZoom());
            if (this.pdfView.isSwipeVertical()) {
                f11 = f17;
                f12 = f18;
                i = pageAtOffset;
                renderRange.leftTop.row = MathUtils.FlutterError(Math.abs(pageOffset - this.pdfView.pdfFile.getPageOffset(renderRange.page, this.pdfView.getZoom())) / f22);
                renderRange.leftTop.col = MathUtils.FlutterError(MathUtils.IsEnabledMessageCompanion(f8 - secondaryPageOffset) / f23);
                renderRange.rightBottom.row = MathUtils.ColorUtils(Math.abs(f6 - this.pdfView.pdfFile.getPageOffset(renderRange.page, this.pdfView.getZoom())) / f22);
                renderRange.rightBottom.col = MathUtils.FlutterError(MathUtils.IsEnabledMessageCompanion(f9 - secondaryPageOffset) / f23);
            } else {
                f11 = f17;
                f12 = f18;
                i = pageAtOffset;
                renderRange.leftTop.col = MathUtils.FlutterError(Math.abs(f8 - this.pdfView.pdfFile.getPageOffset(renderRange.page, this.pdfView.getZoom())) / f23);
                renderRange.leftTop.row = MathUtils.FlutterError(MathUtils.IsEnabledMessageCompanion(pageOffset - secondaryPageOffset) / f22);
                renderRange.rightBottom.col = MathUtils.FlutterError(Math.abs(f9 - this.pdfView.pdfFile.getPageOffset(renderRange.page, this.pdfView.getZoom())) / f23);
                renderRange.rightBottom.row = MathUtils.FlutterError(MathUtils.IsEnabledMessageCompanion(f6 - secondaryPageOffset) / f22);
            }
            linkedList.add(renderRange);
            i2++;
            f15 = f21;
            f16 = f24;
            f17 = f11;
            f18 = f12;
            pageAtOffset = i;
        }
        return linkedList;
    }

    private void loadVisible() {
        float f = this.preloadOffset;
        float f2 = -this.xOffset;
        float width = this.pdfView.getWidth();
        float f3 = -this.yOffset;
        List<RenderRange> renderRangeList = getRenderRangeList(f2 + f, f3 + f, (f2 - width) - f, (f3 - this.pdfView.getHeight()) - f);
        Iterator<RenderRange> it = renderRangeList.iterator();
        while (it.hasNext()) {
            loadThumbnail(it.next().page);
        }
        int iLoadPage = 0;
        for (RenderRange renderRange : renderRangeList) {
            calculatePartSize(renderRange.gridSize);
            iLoadPage += loadPage(renderRange.page, renderRange.leftTop.row, renderRange.rightBottom.row, renderRange.leftTop.col, renderRange.rightBottom.col, Constants.Cache.IsEnabledMessageCompanion - iLoadPage);
            if (iLoadPage >= Constants.Cache.IsEnabledMessageCompanion) {
                return;
            }
        }
    }

    private int loadPage(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = 0;
        while (i2 <= i3) {
            for (int i8 = i4; i8 <= i5; i8++) {
                if (loadCell(i, i2, i8, this.pageRelativePartWidth, this.pageRelativePartHeight)) {
                    i7++;
                }
                if (i7 >= i6) {
                    return i7;
                }
            }
            i2++;
        }
        return i7;
    }

    private boolean loadCell(int i, int i2, int i3, float f, float f2) {
        float f3 = i3 * f;
        float f4 = i2 * f2;
        float f5 = this.partRenderWidth;
        float f6 = this.partRenderHeight;
        float f7 = f3 + f > 1.0f ? 1.0f - f3 : f;
        float f8 = f4 + f2 > 1.0f ? 1.0f - f4 : f2;
        float f9 = f5 * f7;
        float f10 = f6 * f8;
        RectF rectF = new RectF(f3, f4, f7 + f3, f8 + f4);
        if (f9 <= 0.0f || f10 <= 0.0f) {
            return false;
        }
        if (!this.pdfView.cacheManager.upPartIfContained(i, rectF, this.cacheOrder)) {
            this.pdfView.renderingHandler.addRenderingTask(i, f9, f10, rectF, false, this.cacheOrder, this.pdfView.isBestQuality(), this.pdfView.isAnnotationRendering());
        }
        this.cacheOrder++;
        return true;
    }

    private void loadThumbnail(int i) {
        SizeF pageSize = this.pdfView.pdfFile.getPageSize(i);
        float f = pageSize.ColorUtils;
        float f2 = Constants.IsEnabledMessageCompanion;
        float f3 = pageSize.FlutterError;
        float f4 = Constants.IsEnabledMessageCompanion;
        if (this.pdfView.cacheManager.containsThumbnail(i, this.thumbnailRect)) {
            return;
        }
        this.pdfView.renderingHandler.addRenderingTask(i, f * f2, f3 * f4, this.thumbnailRect, true, 0, this.pdfView.isBestQuality(), this.pdfView.isAnnotationRendering());
    }

    void loadPages() {
        this.cacheOrder = 1;
        this.xOffset = -MathUtils.ColorUtilsCompanion(this.pdfView.getCurrentXOffset());
        this.yOffset = -MathUtils.ColorUtilsCompanion(this.pdfView.getCurrentYOffset());
        loadVisible();
    }
}
