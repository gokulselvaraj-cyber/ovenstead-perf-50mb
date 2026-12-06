export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Collateral {
  id: string;
  reasonCode: string;
  effectiveDate: string;
  amount?: number;
  attempts: number;
  externalId: string;
  createdAt?: string;
  branchCode: string;
  active: boolean;
  score?: number;
  reference: string;
  status: string;
  dueDate?: string;
  region: string;
  limitAmount: number;
  expiryDate?: string;
  ratePercent: number;
  feeAmount: number;
  riskBand?: string;
  priority: number;
  approvedBy: string;
  accountId?: string;
  updatedAt: string;
  channel: string;
  productCode?: string;
  term: number;
  customerId: string;
  currency?: string;
  note: string;
}
