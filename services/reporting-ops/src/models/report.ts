export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Report {
  id: string;
  productCode: string;
  active: boolean;
  accountId?: string;
  createdAt: string;
  limitAmount: number;
  note?: string;
  dueDate: string;
  ratePercent: number;
  score?: number;
  term: number;
  status: string;
  updatedAt?: string;
  riskBand: string;
  reference: string;
  attempts?: number;
  feeAmount: number;
  amount: number;
  approvedBy?: string;
  currency: string;
  channel: string;
  branchCode?: string;
  expiryDate: string;
  region: string;
  externalId?: string;
  priority: number;
  effectiveDate: string;
  customerId?: string;
  reasonCode: string;
}
