import { api } from '../common/hhttp-utils';
import type { AxiosError, AxiosResponse } from 'axios';
import { useToast } from 'vue-toast-notification';

const rootName = 'common';
const toast = useToast();

export class CommonService {
  private returnErrorMes(err: unknown): [] {
    const axiosError = err as AxiosError<{
      message: string;
      error: Error;
      errsite: string;
    }>;
    toast.error(
      `${axiosError.status}:${axiosError.response?.data.message}${axiosError.response?.data.errsite}`,
      { dismissible: true, duration: 0 },
    );
    return [];
  }
  async getCombData(CodeType: string): Promise<any[]> {
    try {
      const response = await api().get(rootName + '/getCombData', {
        params: { CodeType },
      });
      return response.data;
    } catch (err) {
      const axiosError = err as AxiosError<{
        message: string;
        error: Error;
        errsite: string;
      }>;
      toast.error(
        `${axiosError.status}:${axiosError.response?.data.message}${axiosError.response?.data.errsite}`,
        { dismissible: true, duration: 0 },
      );
      return [];
    }
  }
}

export default new CommonService();
