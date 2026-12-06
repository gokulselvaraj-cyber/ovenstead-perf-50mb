export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Maturity {
  id: string;
  updatedAt: string;
  currency: string;
  ratePercent?: number;
  status: string;
  effectiveDate: string;
  reasonCode?: string;
  createdAt: string;
  amount: number;
  productCode?: string;
  term: number;
  customerId: string;
  attempts?: number;
  riskBand: string;
  reference: string;
  feeAmount?: number;
  active: boolean;
  note: string;
  externalId?: string;
  dueDate: string;
  accountId: string;
  priority?: number;
  region: string;
  limitAmount: number;
  expiryDate?: string;
  approvedBy: string;
  branchCode: string;
  score?: number;
  channel: string;
}
