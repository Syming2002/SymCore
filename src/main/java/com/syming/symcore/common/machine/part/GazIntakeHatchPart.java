package com.syming.symcore.common.machine.part;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.blockentity.BlockEntityCreationInfo;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.machine.multiblock.part.FluidHatchPartMachine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import org.jetbrains.annotations.Nullable;

public class GazIntakeHatchPart extends FluidHatchPartMachine {

    private int fillAmount;
    private Fluid fillFluid;

    public GazIntakeHatchPart(BlockEntityCreationInfo blockEntityCreationInfo, int tier, int slots, int initialCapacity, int fillAmount) {
        super(blockEntityCreationInfo, tier, IO.IN, initialCapacity, slots);
        this.fillAmount = fillAmount;
    }

    public static int getTankCapacity(int initialCapacity, int tier) {
        return initialCapacity * (1 << Math.max(4, tier));
    }


    @Override
    public void onLoad() {
        super.onLoad();

        this.tankSubs = this.tank.addChangedListener(this::updateTankSubscription);
    }



    @Override
    public void onUnload() {
        super.onUnload();

        if (this.tankSubs != null) {
            this.tankSubs.unsubscribe();
            this.tankSubs = null;
        }
    }

    @Override
    public boolean swapIO() {
        return false;
    }

    protected void updateTankSubscription() {
        updateTankSubscription(getFrontFacing());
    }

    protected void updateTankSubscription(Direction newFacing) {
        if (isWorkingEnabled() && ((this.io.support(IO.IN)))) {
            this.autoIOSubs = subscribeServerTick(this.autoIOSubs, this::autoInput);
        } else if (this.autoIOSubs != null) {
            this.autoIOSubs.unsubscribe();
            this.autoIOSubs = null;
        }
    }

    @Override
    public void clientTick() {
        super.clientTick();

        Direction facing = getFrontFacing();
        BlockPos facingPos = new BlockPos(getBlockPos().getX() + facing.getStepX(), getBlockPos().getY() + facing.getStepY(), getBlockPos().getZ() + facing.getStepZ());
        if (getLevel() != null) {
            if (this.isWorkingEnabled() && getLevel().isEmptyBlock(facingPos)) {
                airParticles();
            }
        }
    }

    protected void autoInput() {
        if (getLevel() != null) {
            if (this.fillFluid == null) {
                if (getLevel().dimension() == Level.NETHER) {
                    this.fillFluid = GTMaterials.NetherAir.getFluid();
                } else if (getLevel().dimension() == Level.END) {
                    this.fillFluid = GTMaterials.EnderAir.getFluid();
                } else {
                    this.fillFluid = GTMaterials.Air.getFluid();
                }
            }

            Direction facing = getFrontFacing();
            BlockPos facingPos = new BlockPos(getBlockPos().getX() + facing.getStepX(), getBlockPos().getY() + facing.getStepY(), getBlockPos().getZ() + facing.getStepZ());


            if (getOffsetTimer() % 20 == 0) {
                if (this.io == IO.IN && getLevel().isEmptyBlock(facingPos)) {
                    int fillAmount = this.tank.fill(new FluidStack(this.fillFluid, this.fillAmount), IFluidHandler.FluidAction.EXECUTE);
                    if (fillAmount == 0 && this.isWorkingEnabled()) {
                        this.workingEnabled = false;
                    } else if (fillAmount > 0 && !this.workingEnabled) {
                        this.workingEnabled = true;
                    }
                }
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void airParticles() {

        float ran = 0.0F;
        ran = GTValues.RNG.nextFloat();

        BlockPos pos = this.getBlockPos();
        Direction facing = this.getFrontFacing();
        float xPos = facing.getStepX() * 0.76F + pos.getX() + 0.25F;
        float yPos = facing.getStepY() * 0.76F + pos.getY() + 0.65F;
        float zPos = facing.getStepZ() * 0.76F + pos.getZ() + 0.25F;

        float ySpd = facing.getStepY() * 0.1F + 0.2F + 0.1F * GTValues.RNG.nextFloat();
        float xSpd;
        float zSpd;

        if (facing.getStepY() == -1) {
            float temp = GTValues.RNG.nextFloat() * 2 * (float) Math.PI;
            xSpd = (float) Math.sin(temp) * 0.1F;
            zSpd = (float) Math.cos(temp) * 0.1F;
            ySpd = -ySpd;
            yPos = yPos - 0.8f;
        } else {
            xSpd = facing.getStepX() * (0.1F + 0.2F * GTValues.RNG.nextFloat());
            zSpd = facing.getStepZ() * (0.1F + 0.2F * GTValues.RNG.nextFloat());
            xSpd = -xSpd;
            zSpd = -zSpd;
        }
        runAirEffect(
                xPos + ran * 0.5F,
                yPos + GTValues.RNG.nextFloat() * 0.5F,
                zPos + GTValues.RNG.nextFloat() * 0.5F,
                xSpd, -ySpd, zSpd);
    }

    @OnlyIn(Dist.CLIENT)
    public void runAirEffect(float xPos, float yPos, float zPos, float xSpd, float ySpd, float zSpd) {
        if (getLevel() != null && getLevel().isClientSide()) {
            getLevel().addParticle(ParticleTypes.CLOUD, xPos, yPos, zPos, xSpd, ySpd, zSpd);
        }
    }
}
