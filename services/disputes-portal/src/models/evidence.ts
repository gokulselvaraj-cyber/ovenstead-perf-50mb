export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Evidence {
  id: string;
  updatedAt: string;
  ratePercent: number;
  branchCode?: string;
  feeAmount: number;
  riskBand: string;
  active?: boolean;
  reasonCode: string;
  reference: string;
  productCode?: string;
  region: string;
  status: string;
  effectiveDate?: string;
  customerId: string;
  currency: string;
  score?: number;
  amount: number;
  term: number;
  note?: string;
  createdAt: string;
  limitAmount: number;
  priority?: number;
  externalId: string;
  channel: string;
  attempts?: number;
  accountId: string;
  dueDate: string;
  expiryDate?: string;
  approvedBy: string;
}
