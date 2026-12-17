package at.tugraz.lsystem.lsysvar;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class LSysVarBlockEntityRender implements BlockEntityRenderer<LSysVarBlockEntity, LSysVarBlockEntityRender.State> {
    public static class State extends BlockEntityRenderState {
        String text = "";
        int color;
    }

    private final Font font;

    public LSysVarBlockEntityRender(BlockEntityRendererProvider.Context context) {
        this.font = context.font();
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(LSysVarBlockEntity entity, State state, float partialTicks, Vec3 cameraPos, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(entity, state, partialTicks, cameraPos, breakProgress);
        state.text = entity.getVariableName();
        state.color = entity.isAlreadyUsed() ? 0xffa00000 : 0xff0000a0;
    }

    @Override
    public void submit(State state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        FormattedCharSequence text = FormattedCharSequence.forward(state.text, Style.EMPTY);
        float x = -font.width(text) / 2f;

        // top face, y up
        poseStack.pushPose();
        poseStack.translate(0.5, 1.01, 0.5);
        poseStack.rotate(Axis.XP.rotationDegrees(90));
        poseStack.scale(1 / 18f, 1 / 18f, 1 / 18f);
        collector.submitText(poseStack, x, 0f, text, false, Font.DisplayMode.NORMAL, state.lightCoords, state.color, 0, 0);
        poseStack.popPose();

        // four side faces
        for (int i = 0; i < 4; i++) {
            Vec3 translation = i % 2 == 0 ? new Vec3(0.51, 0, 0) : new Vec3(0, 0, -0.51);
            translation = translation.scale(i >= 2 ? -1 : 1).add(0.5, 0.5, 0.5);
            poseStack.pushPose();
            poseStack.translate(translation);
            poseStack.rotate(Axis.YP.rotationDegrees((i + 1) * 90));
            poseStack.rotate(Axis.XP.rotationDegrees(180));
            poseStack.scale(1 / 18f, 1 / 18f, 1 / 18f);
            collector.submitText(poseStack, x, 0f, text, false, Font.DisplayMode.NORMAL, state.lightCoords, state.color, 0, 0);
            poseStack.popPose();
        }
    }
}
