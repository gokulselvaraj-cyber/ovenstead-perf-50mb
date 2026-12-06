export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Settlement {
  id: string;
  attempts: number;
  dueDate: string;
  score?: number;
  active: boolean;
  effectiveDate: string;
  channel?: string;
  term: number;
  status: string;
  reasonCode?: string;
  updatedAt: string;
  ratePercent: number;
  amount?: number;
  limitAmount: number;
  currency: string;
  externalId?: string;
  productCode: string;
  priority: number;
  expiryDate?: string;
  branchCode: string;
  customerId: string;
  approvedBy?: string;
  feeAmount: number;
  region: string;
  accountId?: string;
  reference: string;
  createdAt: string;
  note?: string;
  riskBand: string;
}
