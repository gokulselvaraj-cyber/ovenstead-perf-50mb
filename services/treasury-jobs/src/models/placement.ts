export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Placement {
  id: string;
  expiryDate: string;
  productCode: string;
  feeAmount?: number;
  reasonCode: string;
  customerId: string;
  approvedBy?: string;
  currency: string;
  limitAmount: number;
  score?: number;
  riskBand: string;
  updatedAt: string;
  channel?: string;
  reference: string;
  dueDate: string;
  term?: number;
  attempts: number;
  amount: number;
  note?: string;
  active: boolean;
  region: string;
  accountId?: string;
  externalId: string;
  effectiveDate: string;
  createdAt?: string;
  priority: number;
  ratePercent: number;
  status?: string;
  branchCode: string;
}
