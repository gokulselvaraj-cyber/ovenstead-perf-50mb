export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Adjustment {
  id: string;
  channel: string;
  branchCode: string;
  region?: string;
  accountId: string;
  effectiveDate: string;
  riskBand?: string;
  customerId: string;
  approvedBy: string;
  reference?: string;
  currency: string;
  priority: number;
  reasonCode?: string;
  productCode: string;
  active: boolean;
  feeAmount?: number;
  ratePercent: number;
  amount: number;
  createdAt?: string;
  note: string;
  updatedAt: string;
  score?: number;
  externalId: string;
  term: number;
  expiryDate?: string;
  dueDate: string;
  status: string;
  attempts?: number;
  limitAmount: number;
}
