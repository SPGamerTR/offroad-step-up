package com.mementomoney.offroadstepup.compat.create_avionics;


import com.mementomoney.offroadstepup.stuff.BlockEntitiesRegister;
import dan200.computercraft.api.peripheral.IPeripheral;
import dev.simulated_team.simulated.service.ServiceUtil;
import dev.simulated_team.simulated.service.compat.SimPeripheralService;
import ink.astrius.create_avionics.compat.offroad.peripherals.WheelMountPeripheral;

public class CreateAvionicsCompat{

    public static void init() {
        SimPeripheralService service = ServiceUtil.load(SimPeripheralService.class);

        service.addPeripheral(
                BlockEntitiesRegister.COMPACT_WHEEL_MOUNT::get,
                (be, side) -> (IPeripheral) new WheelMountPeripheral(be)
        );

        service.addPeripheral(
                BlockEntitiesRegister.LATERAL_WHEEL_MOUNT::get,
                (be, side) -> (IPeripheral) new WheelMountPeripheral(be)
        );
    }
}
