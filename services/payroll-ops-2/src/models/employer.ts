export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Employer {
  id: string;
  channel: string;
  priority: number;
  attempts?: number;
  customerId: string;
  note: string;
  accountId?: string;
  active: boolean;
  effectiveDate: string;
  approvedBy?: string;
  dueDate: string;
  expiryDate: string;
  branchCode?: string;
  amount: number;
  status: string;
  score?: number;
  currency: string;
  limitAmount: number;
  riskBand?: string;
  createdAt: string;
  feeAmount: number;
  ratePercent?: number;
  region: string;
  reasonCode: string;
  updatedAt?: string;
  externalId: string;
  reference: string;
  productCode?: string;
  term: number;
}
