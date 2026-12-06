export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Placement {
  id: string;
  riskBand: string;
  dueDate: string;
  approvedBy?: string;
  region: string;
  createdAt: string;
  feeAmount?: number;
  expiryDate: string;
  reasonCode: string;
  customerId?: string;
  priority: number;
  active: boolean;
  amount?: number;
  reference: string;
  ratePercent: number;
  currency?: string;
  productCode: string;
  accountId: string;
  note?: string;
  attempts: number;
  externalId: string;
  status?: string;
  limitAmount: number;
  term: number;
  score?: number;
  effectiveDate: string;
  updatedAt: string;
  branchCode?: string;
  channel: string;
}
