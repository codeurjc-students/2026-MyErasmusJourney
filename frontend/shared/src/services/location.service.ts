import type { ApiClient } from "../api/apiClient";
import { type BasicService, createBasicService } from "./basicService";
import type { AddressDTO } from "../models/AddressDTO";


export type LocationService = ReturnType<typeof createLocationService>;

export function createLocationService(api: ApiClient) {
  const basicService = createBasicService(api);

  return {
    getAutofillOptions: (address: string) => getAutofillOptions(basicService, address),
  };
}

async function getAutofillOptions(basicService: BasicService, address: string) {
  let url = "/locations/autocomplete";
  const params = new URLSearchParams();
  params.append("text", String(address));

  if (params.toString()) {
    url = `${url}?${params.toString()}`;
  }

  return basicService.getMethod<AddressDTO[]>(url);
}