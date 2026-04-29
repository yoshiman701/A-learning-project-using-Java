import { javaapi } from '../common/hhttp-utils';
import type { AxiosError } from 'axios';
import { useToast } from 'vue-toast-notification';
import type { vehicleData, userDataType } from '../types/DialogType';

const rootName = 'users';
const toast = useToast();

export class BaseService {
  protected returnErrorMes(err: unknown): void {
    const axiosError = err as AxiosError<{
      message: string;
      error: Error;
      errsite: string;
    }>;
    if(!err.responce) {
      toast.error(`500:ネットワークエラー`, {
        dismissible: true,
        duration: 0,
      });
      return;
    }
    toast.error(`${axiosError.status}:${axiosError.response?.data}`, {
      dismissible: true,
      duration: 0,
    });
    return;
  }
}

export class CommonService extends BaseService {
  // 認証系
  async javaLogin(data: { name: string; password: string }): Promise<any[]> {
    const userData = data;
    try {
      const res = await javaapi().post('/UserLogin', userData); 
      toast.success(`${res.status}:${res.data}`, {
        dismissible: true,
        duration: 2000,
      });
      return res.data;
    } catch (err) {
      this.returnErrorMes(err);
      return [];
    }
  }
  async javaLogout(): Promise<void> {
    try {
      const res = await javaapi().post('/UserLogout');
      toast.success(`${res.status}:${res.data}`, {
        dismissible: true,
        duration: 2000,
      });
    } catch (err) {
      this.returnErrorMes(err);
    }
  }
  // ユーザー系
  async javagetdata(): Promise<userDataType[]> {
    try {
      const res = await javaapi().get(rootName + '/id');
      toast.success(`${res.status}:ユーザーデータを取得しました`, {
        dismissible: true,
        duration: 2000,
      });
      return res.data;
    } catch (err) {
      this.returnErrorMes(err);
      return [];
    }
  }
    async javapostdata(data: { name: string; password: string }): Promise<void> {
    const userData = data;
    try {
      const res = await javaapi().post(rootName + '/postUserData', userData);
      toast.success(`${res.status}:${res.data}`, {
        dismissible: true,
        duration: 2000,
      });
    } catch (err) {
      this.returnErrorMes(err);
    }
  }
  async javaupdatedata(data: userDataType): Promise<void> {
    const userData = data;
    try {
      const res = await javaapi().post(rootName + '/updateUserData', userData);
      console.log(res);
      toast.success(`${res.status}:${res.data}`, {
        dismissible: true,
        duration: 2000,
      });
    } catch (err) {
      this.returnErrorMes(err);
    }
  }
  async javadeletedata(id: number): Promise<void> {
    try {
      const res = await javaapi().delete(rootName + '/deleteData', {
        data: {
          id: id,
        },
      });
      toast.success(`${res.status}:${res.data}`, {
        dismissible: true,
        duration: 2000,
      });
    } catch (err: unknown) {
      this.returnErrorMes(err);
    }
  }
  // 車両系
  async javaGetVheicleData(): Promise<vehicleData[]> {
    try {
      const res = await javaapi().get("vehicle" + '/getVheicleData');
      toast.success(`${res.status}:車両を取得しました`, {
        dismissible: true,
        duration: 2000,
      });
      return res.data;
    } catch (err) {
      this.returnErrorMes(err);
      return [];
    }
  }
  async javaUpdateVehicleData(data: vehicleData): Promise<void> {
    console.log("javaUpdateVehicleData");
    try {
      const res = await javaapi().post("vehicle" + '/updateVehicleData', data);
      toast.success(`${res.status}:${res.data}`, {
        dismissible: true,
        duration: 2000,
      });
    } catch(err) {
      this.returnErrorMes(err);
    }
  }
  async javaDeleteVehicleData(id: number): Promise<void> {
    try {
      const res = await javaapi().delete('/vehicle/deleteVehicleData', {
        data: {
          vehicle_id: id,
        },
      });
      toast.success(`${res.status}:${res.data}`, {
        dismissible: true,
        duration: 2000,
      });
    } catch (err: unknown) {
      console.log(err)
      this.returnErrorMes(err);
    }
  }
}

export default new CommonService();
