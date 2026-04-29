import type { userDataType, vehicleData  } from "../types/DialogType"

export function isUserData(data: any): data is userDataType {
  return (
    data &&
    typeof data.id === "number" &&
    typeof data.name === "string"
  );
}

export function isVehicleData(data: any): data is vehicleData {
  return (
    data &&
    typeof data.vehicle_id === "number" &&
    typeof data.vehicle_name === "string"
  );
}

export const isAuthenticated = () => {
  if (!sessionStorage.getItem('userData')) {
    return false;
  } else {
    return true;
  }
};

export const getUserAuth = () => {
  const userData: { auth: string; token: string } = JSON.parse(
    sessionStorage.getItem('userData') ??
      JSON.stringify(`{auth: '', token: ''}`),
  );
  return userData.auth;
};


