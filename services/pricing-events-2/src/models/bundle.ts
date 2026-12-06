export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Bundle {
  id: string;
  channel: string;
  approvedBy: string;
  priority?: number;
  limitAmount: number;
  ratePercent: number;
  feeAmount?: number;
  reasonCode: string;
  accountId: string;
  customerId?: string;
  updatedAt: string;
  dueDate: string;
  status?: string;
  effectiveDate: string;
  term: number;
  amount?: number;
  expiryDate: string;
  currency: string;
  externalId?: string;
  reference: string;
  region: string;
  productCode?: string;
  branchCode: string;
  note: string;
  attempts?: number;
  active: boolean;
  riskBand: string;
  createdAt?: string;
  score: number;
}
