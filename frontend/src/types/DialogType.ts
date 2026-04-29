export interface userDataType {
  id: number;
  name: string;
  password: string;
  auth: string;
}
export interface titleData {
  title: string;
  key: string;
  align?: "start" | "end" | "center";
  sortable?: boolean;
}
export interface vehicleData {
  vehicle_id: number;
  vehicle_name: string;
  maker_name: string;
  update_date: Date;
}