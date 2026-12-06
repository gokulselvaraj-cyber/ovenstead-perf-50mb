export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface AddressProof {
  id: string;
  term: number;
  limitAmount: number;
  branchCode?: string;
  updatedAt: string;
  createdAt: string;
  channel?: string;
  status: string;
  externalId: string;
  priority?: number;
  customerId: string;
  approvedBy: string;
  productCode?: string;
  currency: string;
  expiryDate: string;
  ratePercent?: number;
  effectiveDate: string;
  feeAmount: number;
  active?: boolean;
  reasonCode: string;
  riskBand: string;
  attempts?: number;
  amount: number;
  region: string;
  accountId?: string;
  score: number;
  note: string;
  reference?: string;
  dueDate: string;
}
